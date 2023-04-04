use "ackley.ddl";

use "definitions/ackley.dl";

use "definitions/core.dl";
use "definitions/ea.dl";

configuration {
	name := "Evolutionary Algorithm with Ackley";
	
	algorithm := 'evolutionary-algorithm' {
		'number-of-generations' := 1000;

	    'size-of-population' := 100;
		'maximum-age' := 100;
	    'maximise' := false;

		'initialisation' := random;
	
		'optimisation-function' := 'optimisation-function-description' {		
			'optimisation-space' := [data 'x:2'];
		    'search-space' := [data 'x:0', data 'x:1'];
		    
		    function := 'benchmark-function' {
		    		benchmark := 'ackley' {
						'a' := 20.0;
						'b' := 0.2;
						'c' := 6.283185307179586;
		    		};
		    };
		};
	
	    'comparator' := 'weighted-sum' {
	    	weights := [1.0];
	    };

		genotype := [
			'double-chromosome' {
				genes:= [
					gene {content:= data 'x:0';}
				];
			},
			'double-chromosome' {
				genes:= [
					gene {content:= data 'x:1';}
				];
			}		
		];
	
		handlers := [];
		
		selectors := selectors {
			offspring := 'elite-selector' {
				'size-factor' := 0.3;
				'non-elite-selector' := 'tournament-selector' {
					'size-factor' := 0.1;
				};				
			};
			survivor := 'elite-selector' {
				'size-factor' := 0.3;
				'non-elite-selector' := 'tournament-selector' {
					'size-factor' := 0.1;
				};	
			};
		};
		
		alterers := alterers {
			crossover := [
				'correlation-line-crossover' {
					position := 0.3; 
					probability := 0.6;
					threshold := 0.7;
					
				}
			];
			mutator := [
				'correlation-gaussian-mutator' {
					probability := 0.8;
					threshold:= 0.7;
				}
			];
		};

	};
	
	statistics := statistics {
		writer := ['best-candidate-statistics'];
	};
}